package com.jashnasolutions.anuragamatrimony.HelperClass;

public class Occ_Occupational {
    public String name;
    public boolean checked;

    public Occ_Occupational(String name, boolean checked) {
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