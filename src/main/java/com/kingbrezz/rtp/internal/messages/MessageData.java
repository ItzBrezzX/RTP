package com.kingbrezz.rtp.internal.messages;

import com.kingbrezz.rtp.internal.file.FileData;

public interface MessageData {
   String section();

   String prefix();

   FileData file();

   default String get() {
      return this.file().getString(this.prefix() + this.section());
   }
}
