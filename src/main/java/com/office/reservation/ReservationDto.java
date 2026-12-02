
package com.office.reservation;

public class ReservationDto {

    private int resNo;
    private String memId;
    private String hairSalonName;
    private String heirType;
    private String resTime;

    public ReservationDto() {
    }

    public ReservationDto(String memId, String hairSalonName,
            String heirType, String resTime) {

        this.memId = memId;
        this.hairSalonName = hairSalonName;
        this.heirType = heirType;
        this.resTime = resTime;
    }
    
    public int getResNo() {
        return resNo;
    }

    public void setResNo(int resNo) {
        this.resNo = resNo;
    }

    public String getMemId() {
        return memId;
    }

    public void setMemId(String memId) {
        this.memId = memId;
    }

    public String getHairSalonName() {
        return hairSalonName;
    }

    public void setHairSalonName(String hairSalonName) {
        this.hairSalonName = hairSalonName;
    }

    public String getHeirType() {
        return heirType;
    }

    public void setHeirType(String heirType) {
        this.heirType = heirType;
    }

    public String getResTime() {
        return resTime;
    }

    public void setResTime(String resTime) {
        this.resTime = resTime;
    }
}
