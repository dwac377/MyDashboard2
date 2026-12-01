package com.office.todolist;

public class TodoListDto {

	private int listNo;
	private String listWord;
	private String memId;
	private int checkBox;
	private String listRegDate;	
	private String listModDate;
	
	public TodoListDto() {}

	public TodoListDto(int listNo, String listWord, String memId, int checkBox, String listRegDate,
			String listModDate) {
		this.listNo = listNo;
		this.listWord = listWord;
		this.memId = memId;
		this.checkBox = checkBox;
		this.listRegDate = listRegDate;
		this.listModDate = listModDate;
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

	public int getCheckBox() {
		return checkBox;
	}

	public void setCheckBox(int checkBox) {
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
	
}
