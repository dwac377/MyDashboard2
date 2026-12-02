package com.office.todolist;

import com.office.member.MemberDto;

public class TodoListDto {

	private int listNo;
	private String listWord;
	private String memId;
	private Boolean checkBox;
	private String listRegDate;	
	private String listModDate;
	private MemberDto memberDto;
	
	
	public TodoListDto() {}


	public TodoListDto(int listNo, String listWord, String memId, Boolean checkBox, String listRegDate,
			String listModDate) {
	
		this.listNo = listNo;
		this.listWord = listWord;
		this.memId = memId;
		this.checkBox = checkBox;
		this.listRegDate = listRegDate;
		this.listModDate = listModDate;
	}
	
	
	public TodoListDto(String listWord, String memId) {
		this.listWord = listWord;
		this.memId = memId;
	}


	public int getListNo() {
		return listNo;
	}


	public void setListNo(int listNo) {
		this.listNo = listNo;
	}


	public String getListWord() {
		return listWord;
	}


	public void setListWord(String listWord) {
		this.listWord = listWord;
	}


	public String getMemId() {
		return memId;
	}


	public void setMemId(String memId) {
		this.memId = memId;
	}


	public Boolean getCheckBox() {
		return checkBox;
	}


	public void setCheckBox(Boolean checkBox) {
		this.checkBox = checkBox;
	}


	public String getListRegDate() {
		return listRegDate;
	}


	public void setListRegDate(String listRegDate) {
		this.listRegDate = listRegDate;
	}


	public String getListModDate() {
		return listModDate;
	}


	public void setListModDate(String listModDate) {
		this.listModDate = listModDate;
	}


	public MemberDto getMemberDto() {
		return memberDto;
	}


	public void setMemberDto(MemberDto memberDto) {
		this.memberDto = memberDto;
	}

	
	
}