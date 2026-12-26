import {
  Client,
  GatewayIntentBits,
  REST,
  Routes,
  SlashCommandBuilder
} from "discord.js";

const required = ["DISCORD_TOKEN", "DISCORD_CLIENT_ID", "GITHUB_TOKEN", "GITHUB_REPOSITORY"];
for (const key of required) {
  if (!process.env[key]) throw new Error(`Missing environment variable: ${key}`);
}

const allowedUserIds = new Set(
  (process.env.ALLOWED_USER_IDS || "").split(",").map(v => v.trim()).filter(Boolean)
);
const allowedRoleIds = new Set(
  (process.env.ALLOWED_ROLE_IDS || "").split(",").map(v => v.trim()).filter(Boolean)
);
const branch = process.env.BUILD_BRANCH || "main";
const repository = process.env.GITHUB_REPOSITORY;

const command = new SlashCommandBuilder()
  .setName("build")
  .setDescription("Start the RTP GitHub Actions build.");

const rest = new REST({ version: "10" }).setToken(process.env.DISCORD_TOKEN);
const client = new Client({ intents: [GatewayIntentBits.Guilds] });

async function registerCommand() {
  const body = [command.toJSON()];
  if (process.env.DISCORD_GUILD_ID) {
    await rest.put(
      Routes.applicationGuildCommands(
        process.env.DISCORD_CLIENT_ID,
        process.env.DISCORD_GUILD_ID
      ),
      { body }
    );
  } else {
    await rest.put(
      Routes.applicationCommands(process.env.DISCORD_CLIENT_ID),
      { body }
    );
  }
}

function canBuild(interaction) {
  const userAllowed = allowedUserIds.has(interaction.user.id);
  const memberRoles = interaction.member?.roles?.cache;
  const roleAllowed = memberRoles?.some(role => allowedRoleIds.has(role.id)) ?? false;
  return userAllowed || roleAllowed;
}

client.once("ready", () => {
  console.log(`RTP build bot ready as ${client.user.tag}`);
});

client.on("interactionCreate", async interaction => {
  if (!interaction.isChatInputCommand() || interaction.commandName !== "build") return;

  if (!canBuild(interaction)) {
    await interaction.reply({
      content: "You are not authorized to start builds.",
      ephemeral: true
    });
    return;
  }

  await interaction.deferReply({ ephemeral: true });

  try {
    const response = await fetch(`https://api.github.com/repos/${repository}/dispatches`, {
      method: "POST",
      headers: {
        "Accept": "application/vnd.github+json",
        "Authorization": `Bearer ${process.env.GITHUB_TOKEN}`,
        "X-GitHub-Api-Version": "2022-11-28",
        "Content-Type": "application/json"
      },
      body: JSON.stringify({
        event_type: "build-from-discord",
        client_payload: {
          branch,
          requested_by: interaction.user.tag,
          requested_by_id: interaction.user.id
        }
      })
    });

    if (!response.ok) {
      const details = await response.text();
      throw new Error(`GitHub API ${response.status}: ${details.slice(0, 500)}`);
    }

    await interaction.editReply(
      `Build requested for \`${repository}\` on branch \`${branch}\`. Check the repository Actions tab for progress and artifacts.`
    );
  } catch (error) {
    console.error(error);
    await interaction.editReply("Could not start the GitHub Actions build. Check the bot logs and GitHub token permissions.");
  }
});

await registerCommand();
await client.login(process.env.DISCORD_TOKEN);
