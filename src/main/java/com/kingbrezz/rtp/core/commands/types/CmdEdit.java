package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.commands.RTPCommandHelpable;
import com.kingbrezz.rtp.core.rtp.RTP_SHAPE;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.helpers.HelperRTP_EditWorlds;
import com.kingbrezz.rtp.internal.messages.MessagesCore;
import com.kingbrezz.rtp.internal.messages.MessagesHelp;
import com.kingbrezz.rtp.internal.messages.MessagesUsage;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.RTPWorld;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WORLD_TYPE;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CmdEdit implements RTPCommand, RTPCommandHelpable {
   public String getName() {
      return "edit";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      if (args.length >= 4) {
         for(RTP_CMD_EDIT cmd : CmdEdit.RTP_CMD_EDIT.values()) {
            if (cmd.name().equalsIgnoreCase(args[1])) {
               switch (cmd) {
                  case CUSTOMWORLD:
                     if (args.length >= 5) {
                        for(World world : Bukkit.getWorlds()) {
                           if (world.getName().equals(args[2])) {
                              for(RTP_CMD_EDIT_SUB sub_cmd : CmdEdit.RTP_CMD_EDIT_SUB.values()) {
                                 if (sub_cmd.name().equalsIgnoreCase(args[3])) {
                                    HelperRTP_EditWorlds.editCustomWorld(sendi, sub_cmd, world.getName(), args[4]);
                                    return;
                                 }
                              }

                              this.usage(sendi, label, cmd);
                              return;
                           }
                        }

                        MessagesCore.NOTEXIST.send(sendi, args[2]);
                        return;
                     }

                     this.usage(sendi, label, cmd);
                     return;
                  case LOCATION:
                     if (args.length >= 5) {
                        for(Map.Entry<String, RTPWorld> location : RTP.getInstance().getRTP().getRTPworldLocations().entrySet()) {
                           if (((String)location.getKey()).equals(args[2])) {
                              for(RTP_CMD_EDIT_SUB sub_cmd : CmdEdit.RTP_CMD_EDIT_SUB.values()) {
                                 if (sub_cmd.name().equalsIgnoreCase(args[3])) {
                                    HelperRTP_EditWorlds.editLocation(sendi, sub_cmd, (String)location.getKey(), args[4]);
                                    return;
                                 }
                              }

                              this.usage(sendi, label, cmd);
                              return;
                           }
                        }

                        this.usage(sendi, label, cmd);
                        return;
                     }

                     this.usage(sendi, label, cmd);
                     return;
                  case PERMISSION_GROUP:
                     if (RTP.getInstance().getSettings().isPermissionGroupEnabled() && args.length >= 6) {
                        for(String group : RTP.getInstance().getRTP().getPermissionGroups().keySet()) {
                           if (group.equals(args[2])) {
                              Iterator var30 = Bukkit.getWorlds().iterator();
                              if (var30.hasNext()) {
                                 World world = (World)var30.next();
                                 if (world.getName().equals(args[3])) {
                                    for(RTP_CMD_EDIT_SUB sub_cmd : CmdEdit.RTP_CMD_EDIT_SUB.values()) {
                                       if (sub_cmd.name().toLowerCase().startsWith(args[4].toLowerCase())) {
                                          HelperRTP_EditWorlds.editPermissionGroup(sendi, sub_cmd, group, world.getName(), args[5]);
                                          return;
                                       }
                                    }

                                    this.usage(sendi, label, cmd);
                                    return;
                                 }

                                 MessagesCore.NOTEXIST.send(sendi, args[3]);
                                 return;
                              }
                           }
                        }
                     }

                     this.usage(sendi, label, cmd);
                     return;
                  case DEFAULT:
                     for(RTP_CMD_EDIT_SUB sub_cmd : CmdEdit.RTP_CMD_EDIT_SUB.values()) {
                        if (sub_cmd.name().equalsIgnoreCase(args[2].toLowerCase())) {
                           HelperRTP_EditWorlds.editDefault(sendi, sub_cmd, args[3]);
                           return;
                        }
                     }

                     this.usage(sendi, label, cmd);
                     return;
                  case WORLD_TYPE:
                     for(World world : Bukkit.getWorlds()) {
                        if (world.getName().equals(args[2])) {
                           HelperRTP_EditWorlds.editWorldtype(sendi, args[2], args[3]);
                           return;
                        }
                     }

                     MessagesCore.NOTEXIST.send(sendi, args[2]);
                     return;
                  case OVERRIDE:
                     for(World world : Bukkit.getWorlds()) {
                        if (world.getName().equals(args[2])) {
                           HelperRTP_EditWorlds.editOverride(sendi, args[2], args[3]);
                           return;
                        }
                     }

                     MessagesCore.NOTEXIST.send(sendi, args[2]);
                     return;
                  case BLACKLISTEDBLOCKS:
                     if (args[2].equalsIgnoreCase("add")) {
                        HelperRTP_EditWorlds.editBlacklisted(sendi, args[3], true);
                     } else if (args[2].equalsIgnoreCase("remove")) {
                        HelperRTP_EditWorlds.editBlacklisted(sendi, args[3], false);
                     } else {
                        this.usage(sendi, label, cmd);
                     }

                     return;
               }
            }
         }
      } else if (args.length >= 2) {
         for(RTP_CMD_EDIT cmd : CmdEdit.RTP_CMD_EDIT.values()) {
            if (cmd.name().toLowerCase().startsWith(args[1].toLowerCase())) {
               this.usage(sendi, label, cmd);
               return;
            }
         }
      }

      this.usage(sendi, label, (RTP_CMD_EDIT)null);
   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      List<String> list = new ArrayList();
      if (args.length == 2) {
         for(RTP_CMD_EDIT cmd : CmdEdit.RTP_CMD_EDIT.values()) {
            if (cmd.name().toLowerCase().startsWith(args[1].toLowerCase())) {
               list.add(cmd.name().toLowerCase());
            }
         }
      } else if (args.length == 3) {
         for(RTP_CMD_EDIT cmd : CmdEdit.RTP_CMD_EDIT.values()) {
            if (cmd.name().equalsIgnoreCase(args[1])) {
               switch (cmd) {
                  case CUSTOMWORLD:
                  case WORLD_TYPE:
                  case OVERRIDE:
                     for(World world : Bukkit.getWorlds()) {
                        if (world.getName().toLowerCase().startsWith(args[2].toLowerCase())) {
                           list.add(world.getName());
                        }
                     }
                     break;
                  case LOCATION:
                     for(String location : RTP.getInstance().getRTP().getRTPworldLocations().keySet()) {
                        if (location.toLowerCase().startsWith(args[2].toLowerCase())) {
                           list.add(location);
                        }
                     }
                     break;
                  case PERMISSION_GROUP:
                     for(String group : RTP.getInstance().getRTP().getPermissionGroups().keySet()) {
                        if (group.toLowerCase().startsWith(args[2].toLowerCase())) {
                           list.add(group);
                        }
                     }
                     break;
                  case DEFAULT:
                     list.addAll(this.tabCompleteSub(args, cmd));
                     break;
                  case BLACKLISTEDBLOCKS:
                     list.add("add");
                     list.add("remove");
               }
            }
         }
      } else if (args.length == 4) {
         for(RTP_CMD_EDIT cmd : CmdEdit.RTP_CMD_EDIT.values()) {
            if (cmd.name().equalsIgnoreCase(args[1])) {
               switch (cmd) {
                  case CUSTOMWORLD:
                  case LOCATION:
                     list.addAll(this.tabCompleteSub(args, cmd));
                     break;
                  case PERMISSION_GROUP:
                     for(World world : Bukkit.getWorlds()) {
                        if (world.getName().toLowerCase().startsWith(args[3].toLowerCase())) {
                           list.add(world.getName());
                        }
                     }
                     break;
                  case DEFAULT:
                     if (args[2].equalsIgnoreCase(CmdEdit.RTP_CMD_EDIT_SUB.CENTER_X.name())) {
                        list.add(String.valueOf(((Player)sendi).getLocation().getBlockX()));
                     } else if (args[2].equalsIgnoreCase(CmdEdit.RTP_CMD_EDIT_SUB.CENTER_Z.name())) {
                        list.add(String.valueOf(((Player)sendi).getLocation().getBlockZ()));
                     }
                     break;
                  case WORLD_TYPE:
                     for(WORLD_TYPE _type : WORLD_TYPE.values()) {
                        list.add(_type.name());
                     }
                     break;
                  case OVERRIDE:
                     for(World world : Bukkit.getWorlds()) {
                        if (world.getName().toLowerCase().startsWith(args[2].toLowerCase())) {
                           list.add(world.getName());
                        }
                     }

                     list.add("REMOVE_OVERRIDE");
                     break;
                  case BLACKLISTEDBLOCKS:
                     if (args[2].equalsIgnoreCase("add")) {
                        for(Material block : Material.values()) {
                           if (list.size() > 20) {
                              break;
                           }

                           if (block.name().startsWith(args[3].toUpperCase())) {
                              list.add(block.name());
                           }
                        }
                     } else if (args[2].equalsIgnoreCase("remove")) {
                        for(String block : RTP.getInstance().getRTP().getBlockList()) {
                           if (block.startsWith(args[3])) {
                              list.add(block);
                           }
                        }
                     }
               }
            }
         }
      } else if (args.length == 5) {
         for(RTP_CMD_EDIT cmd : CmdEdit.RTP_CMD_EDIT.values()) {
            if (cmd.name().equalsIgnoreCase(args[1])) {
               switch (cmd) {
                  case CUSTOMWORLD:
                  case LOCATION:
                     if (args[3].equalsIgnoreCase(CmdEdit.RTP_CMD_EDIT_SUB.CENTER_X.name())) {
                        list.add(String.valueOf(((Player)sendi).getLocation().getBlockX()));
                     } else if (args[3].equalsIgnoreCase(CmdEdit.RTP_CMD_EDIT_SUB.CENTER_Z.name())) {
                        list.add(String.valueOf(((Player)sendi).getLocation().getBlockZ()));
                     } else if (args[3].equalsIgnoreCase(CmdEdit.RTP_CMD_EDIT_SUB.SHAPE.name())) {
                        for(RTP_SHAPE shape : RTP_SHAPE.values()) {
                           list.add(shape.name().toLowerCase());
                        }
                     }
                     break;
                  case PERMISSION_GROUP:
                     list.addAll(this.tabCompleteSub(args, cmd));
               }
            }
         }
      } else if (args.length == 6) {
         for(RTP_CMD_EDIT cmd : CmdEdit.RTP_CMD_EDIT.values()) {
            if (cmd.name().equalsIgnoreCase(args[1])) {
               switch (cmd) {
                  case PERMISSION_GROUP:
                     if (args[4].equalsIgnoreCase(CmdEdit.RTP_CMD_EDIT_SUB.CENTER_X.name())) {
                        list.add(String.valueOf(((Player)sendi).getLocation().getBlockX()));
                     } else if (args[4].equalsIgnoreCase(CmdEdit.RTP_CMD_EDIT_SUB.CENTER_Z.name())) {
                        list.add(String.valueOf(((Player)sendi).getLocation().getBlockZ()));
                     } else if (args[4].equalsIgnoreCase(CmdEdit.RTP_CMD_EDIT_SUB.SHAPE.name())) {
                        for(RTP_SHAPE shape : RTP_SHAPE.values()) {
                           list.add(shape.name().toLowerCase());
                        }
                     }
               }
            }
         }
      }

      return list;
   }

   private List<String> tabCompleteSub(String[] args, RTP_CMD_EDIT cmd) {
      List<String> list = new ArrayList();

      for(RTP_CMD_EDIT_SUB sub_cmd : CmdEdit.RTP_CMD_EDIT_SUB.values()) {
         if (sub_cmd.name().toLowerCase().startsWith(args[args.length - 1].toLowerCase())) {
            list.add(sub_cmd.name().toLowerCase());
         }
      }

      return list;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.EDIT;
   }

   private void usage(CommandSender sendi, String label, RTP_CMD_EDIT type) {
      if (type != null) {
         switch (type) {
            case CUSTOMWORLD:
               MessagesUsage.EDIT_WORLD.send(sendi, label);
               break;
            case LOCATION:
               MessagesUsage.EDIT_LOCATION.send(sendi, label);
               break;
            case PERMISSION_GROUP:
               MessagesUsage.EDIT_PERMISSIONGROUP.send(sendi, label);
               break;
            case DEFAULT:
               MessagesUsage.EDIT_DEFAULT.send(sendi, label);
               break;
            case WORLD_TYPE:
               MessagesUsage.EDIT_WORLDTYPE.send(sendi, label);
               break;
            case OVERRIDE:
               MessagesUsage.EDIT_OVERRIDE.send(sendi, label);
               break;
            case BLACKLISTEDBLOCKS:
               MessagesUsage.EDIT_BLACKLISTEDBLLOCKS.send(sendi, label);
         }
      } else {
         MessagesUsage.EDIT_BASE.send(sendi, label);
      }

   }

   public String getHelp() {
      return MessagesHelp.EDIT.get();
   }

   public static enum RTP_CMD_EDIT {
      CUSTOMWORLD,
      PERMISSION_GROUP,
      LOCATION,
      DEFAULT,
      WORLD_TYPE,
      OVERRIDE,
      BLACKLISTEDBLOCKS;

      // $FF: synthetic method
      private static RTP_CMD_EDIT[] $values() {
         return new RTP_CMD_EDIT[]{CUSTOMWORLD, PERMISSION_GROUP, LOCATION, DEFAULT, WORLD_TYPE, OVERRIDE, BLACKLISTEDBLOCKS};
      }
   }

   public static enum RTP_CMD_EDIT_SUB {
      CENTER_X("CenterX", "INT"),
      CENTER_Z("CenterZ", "INT"),
      MAXRAD("MaxRadius", "INT"),
      MINRAD("MinRadius", "INT"),
      MAXY("MaxY", "INT"),
      MINY("MinY", "INT"),
      PRICE("Price", "INT"),
      SHAPE("Shape", "SHAPE"),
      USEWORLDBORDER("UseWorldBorder", "BOL");

      private final String type;
      private final String str;

      private RTP_CMD_EDIT_SUB(String str, String type) {
         this.str = str;
         this.type = type;
      }

      public String get() {
         return this.str;
      }

      public Object getResult(String input) {
         if (this.type.equalsIgnoreCase("INT")) {
            return Integer.parseInt(input);
         } else if (this.type.equalsIgnoreCase("BOL")) {
            return Boolean.valueOf(input);
         } else if (this.type.equalsIgnoreCase("STR")) {
            return Collections.singletonList(input);
         } else if (this.type.equalsIgnoreCase("SHAPE")) {
            try {
               return RTP_SHAPE.valueOf(input.toUpperCase()).name();
            } catch (IllegalArgumentException var3) {
               return null;
            }
         } else {
            return null;
         }
      }

      // $FF: synthetic method
      private static RTP_CMD_EDIT_SUB[] $values() {
         return new RTP_CMD_EDIT_SUB[]{CENTER_X, CENTER_Z, MAXRAD, MINRAD, MAXY, MINY, PRICE, SHAPE, USEWORLDBORDER};
      }
   }
}
