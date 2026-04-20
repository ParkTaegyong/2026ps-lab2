package J071.model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TodoItem {
    String title;
    String desc;
    Date day;

    public TodoItem(String title, String desc) {
        this.title = title;
        this.desc = desc;
        this.day = new Date();
    }
    public String getTitle(){
        return this.title;
    }
    public void setTitle(String title){
        this.title = title;
    }

    public void setContext(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public Date getDay() {
        return day;
    }

    public void setDay(Date day) {
        this.day = day;
    }

    @Override
   public String toString(){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        return String.format("[ %s ] %s - %s",title, desc, sdf.format(this.day));
   }
}
