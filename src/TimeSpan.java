public class TimeSpan {
    private int hours;
    private int minutes;

    public TimeSpan() {
        this.hours = 0;
        this.minutes = 0;
    }

    public TimeSpan(int minutes) {
        if (minutes < 0) {
            throw new IllegalInputTimeSpanException("Minutes can't be negative");
        }
        this.hours = minutes / 60;
        this.minutes = minutes % 60;
    }

    public TimeSpan(int hours, int minutes) {
        if (hours < 0) {
            throw new IllegalInputTimeSpanException("Hours should be more than 0");
        }
        if (minutes > 59 || minutes < 0) {
            throw new IllegalInputTimeSpanException("Minutes can't be more than 59 or negative");
        }
        this.hours = hours;
        this.minutes = minutes;
    }

    public TimeSpan(TimeSpan timeSpan) {
        if (timeSpan == null) {
            throw new IllegalInputTimeSpanException("TimeSpan can't be null");
        }
        this.hours = timeSpan.getHours();
        this.minutes = timeSpan.getMinutes();
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public void add(int hours, int minutes) {
        if (hours < 0) {
            throw new IllegalTimeSpanOperationException("Hours can't be negative");
        }
        if (minutes < 0 || minutes > 59) {
            throw new IllegalTimeSpanOperationException("Minutes should be between 0 and 59");
        }

        this.hours = this.hours + hours + ((this.minutes + minutes) / 60);
        this.minutes = (this.minutes + minutes) % 60;
    }

    public void add(int minutes) {
        if (minutes < 0) {
            throw new IllegalTimeSpanOperationException("Minutes can't be negative");
        }

        this.hours = this.hours + ((this.minutes + minutes) / 60);
        this.minutes = (this.minutes + minutes) % 60;
    }

    public void add(TimeSpan timeSpan) {
        if (timeSpan == null) {
            throw new IllegalTimeSpanOperationException("TimeSpan to add can't be null");
        }
        int addedHours = timeSpan.getHours();
        int totalMinutes = this.minutes + timeSpan.getMinutes();
        this.hours = this.hours + addedHours + totalMinutes / 60;
        this.minutes = totalMinutes % 60;
    }

    public void subtract(int hours, int minutes) {
        if (hours < 0) {
            throw new IllegalTimeSpanOperationException("Hours can't be negative");
        }
        if (minutes < 0 || minutes > 59) {
            throw new IllegalTimeSpanOperationException("Minutes should be between 0 and 59");
        }
        int leftMinutes = (this.hours * 60 + this.minutes) - (hours * 60 + minutes);
        if (leftMinutes < 0) {
            throw new NegativeTimeSpanException("Subtraction result can't be negative");
        }
        this.hours = leftMinutes / 60;
        this.minutes = leftMinutes % 60;
    }

    public void subtract(int minutes) {
        if (minutes < 0) {
            throw new IllegalTimeSpanOperationException("Minutes can't be negative");
        }
        int leftMinutes = (this.hours * 60 + this.minutes) - minutes;
        if (leftMinutes < 0) {
            throw new NegativeTimeSpanException("Subtraction result can't be negative");
        }
        this.hours = leftMinutes / 60;
        this.minutes = leftMinutes % 60;
    }

    public void subtract(TimeSpan timeSpan) {
        if (timeSpan == null) {
            throw new IllegalTimeSpanOperationException("TimeSpan to subtract can't be null");
        }
        int leftMinutes = (this.hours * 60 + this.minutes)
                - (timeSpan.getHours() * 60 + timeSpan.getMinutes());
        if (leftMinutes < 0) {
            throw new NegativeTimeSpanException("Subtraction result can't be negative");
        }
        this.hours = leftMinutes / 60;
        this.minutes = leftMinutes % 60;
    }

    public double getTotalHours() {
        return this.hours + ((double) this.minutes / 60);
    }

    public int getTotalMinutes() {
        return this.hours * 60 + this.minutes;
    }

    public void scale(int factor) {
        if (factor <= 0) {
            throw new IllegalScaleFactorException("Factor must be greater than 0");
        }
        int totalMinutes = (this.hours * 60 + this.minutes) * factor;
        this.hours = totalMinutes / 60;
        this.minutes = totalMinutes % 60;
    }
}
