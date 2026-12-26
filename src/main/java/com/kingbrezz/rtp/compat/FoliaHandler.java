package com.kingbrezz.rtp.compat;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.lib.folialib.FoliaLib;
import com.kingbrezz.rtp.lib.folialib.impl.ServerImplementation;

public class FoliaHandler {
   private ServerImplementation SERVER_IMPLEMENTATION;

   public void load() {
      this.SERVER_IMPLEMENTATION = (new FoliaLib(RTP.getInstance())).getImpl();
   }

   public ServerImplementation get() {
      return this.SERVER_IMPLEMENTATION;
   }
}
