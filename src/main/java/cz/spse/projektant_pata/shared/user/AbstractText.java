package cz.spse.projektant_pata.shared.user;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public abstract class AbstractText implements Serializable {
    String content;
    String timestamp;

    protected AbstractText(String content){
        this.content = content;
        this.timestamp = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    public String getContent() {
        return content;
    }
    public String getTimestamp() {
        return timestamp;
    }
}
