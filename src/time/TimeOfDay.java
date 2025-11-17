package time;

import java.util.Objects;

public class TimeOfDay implements  Comparable<TimeOfDay>{

    //часы (от 0 до 23)
    private int hours;
    //минуты (от 0 до 59)
    private int minutes;

    public TimeOfDay(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    public int getHours() {
        return this.hours;
    }

    public int getMinutes() {
        return this.minutes;
    }

    @Override
    public int compareTo(TimeOfDay o) {
        int time = Integer.compare(this.hours, o.hours);
        if (time != 0){
            return time;
        }
        return Integer.compare(this.minutes, o.minutes);
    }
    @Override
    public String toString(){
        return "hours : " + hours + " : " +
                " minutes - " + minutes ;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TimeOfDay day = (TimeOfDay) o;
        return Objects.equals(this.hours, day.hours) &&
                Objects.equals(this.minutes, day.minutes);
    }
    @Override
    public int hashCode(){
        return Objects.hash(hours,minutes);
    }

}