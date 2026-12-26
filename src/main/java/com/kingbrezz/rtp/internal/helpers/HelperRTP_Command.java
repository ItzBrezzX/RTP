package com.kingbrezz.rtp.internal.helpers;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;

public class HelperRTP_Command {
   public static void registerCommand(RTPCommand cmd, boolean forced) {
      RTP.getInstance().getCmd().registerCommand(cmd, forced);
   }
}
