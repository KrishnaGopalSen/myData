package com.jashnasolutions.anuragamatrimony.HelperClass;

public class Edu_Occupational {
    public String name;
    public boolean checked;

    public Edu_Occupational(String name, boolean checked) {
        this.name = name;
        this.checked = checked;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public boolean isChecked() {
        return checked;
    }
}