package com.office.diary;

public class DiaryDto {

	// only diary
	private int diaryNo;
	private String diaryWord;
	private String diaryRegDate;
	private String diaryModDate;
	
	// only member
	private String memId;
	private String memPw;
	private String memMail;
	private String memPhone;
	
	public DiaryDto() { }

	public DiaryDto(int diaryNo, String diaryWord, String memId, String diaryRegDate, String diaryModDate) {
		this.diaryNo = diaryNo;
		this.diaryWord = diaryWord;
		this.memId = memId;
		this.diaryRegDate = diaryRegDate;
		this.diaryModDate = diaryModDate;
	}	
	
	public DiaryDto(String diaryWord, String memId) {
		this.diaryWord = diaryWord;
		this.memId = memId;
	}

	public int getDiaryNo() {
		return diaryNo;
	}

	public void setDiaryNo(int diaryNo) {
		this.diaryNo = diaryNo;
	}

	public String getDiaryWord() {
		return diaryWord;
	}

	public void setDiaryWord(String diaryWord) {
		this.diaryWord = diaryWord;
	}

	public String getMemId() {
		return memId;
	}

	public void setMemId(String memId) {
		this.memId = memId;
	}

	public String getDiaryRegDate() {
		return diaryRegDate;
	}

	public void setDiaryRegDate(String diaryRegDate) {
		this.diaryRegDate = diaryRegDate;
	}

	public String getDiaryModDate() {
		return diaryModDate;
	}

	public void setDiaryModDate(String diaryModDate) {
		this.diaryModDate = diaryModDate;
	}

	public String getMemPw() {
		return memPw;
	}

	public void setMemPw(String memPw) {
		this.memPw = memPw;
	}

	public String getMemMail() {
		return memMail;
	}

	public void setMemMail(String memMail) {
		this.memMail = memMail;
	}

	public String getMemPhone() {
		return memPhone;
	}

	public void setMemPhone(String memPhone) {
		this.memPhone = memPhone;
	}

}