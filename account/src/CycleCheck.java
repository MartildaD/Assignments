public class CycleCheck {
    private int day;
    private int month;
    private int year;
    private static final int[] DAYS_IN_EACH_MONTH = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public CycleCheck(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }


    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public CycleCheck plusDays(int numberOfDays) {
        int newDay = day;
        int newMonth = month;
        int newYear = year;
        for(int count = 0; count < numberOfDays; count++){
            newDay++;

            if(newDay > DAYS_IN_EACH_MONTH[newMonth - 1] ){
                newDay =1;
                newMonth++;
                if(newMonth > 12) {
                    newMonth = 1;
                    newYear++;


                }
            }
        }
        return new CycleCheck(newDay, newMonth, newYear);
    }

}
