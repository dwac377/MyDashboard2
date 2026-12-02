package com.office.memo;

public class MemoDto {
	
	private int memoNo;
	private String memId;
	private String memoTitle;
	private String memoContent;
	private String memoRegDate;
	private String memoModDate;
	

	public MemoDto(int memoNo, String memId, String memoTitle, String memoContent, String memoRegDate,
			String memoModDate) {
		super();
		this.memoNo = memoNo;
		this.memId = memId;
		this.memoTitle = memoTitle;
		this.memoContent = memoContent;
		this.memoRegDate = memoRegDate;
		this.memoModDate = memoModDate;
	}
	
	

	public MemoDto(int memoNo, String memId, String memoTitle, String memoContent) {
		super();
		this.memoNo = memoNo;
		this.memId = memId;
		this.memoTitle = memoTitle;
		this.memoContent = memoContent;
	}



	public MemoDto(String memoTitle, String memoContent) {
		this.memoTitle = memoTitle;
		this.memoContent = memoContent;
	}
	
	


	public int getMemoNo() {
		return memoNo;
	}

	public void setMemoNo(int memoNo) {
		this.memoNo = memoNo;
	}

	public String getMemId() {
		return memId;
	}

	public void setMemId(String memId) {
		this.memId = memId;
	}

	public String getMemoTitle() {
		return memoTitle;
	}

	public void setMemoTitle(String memoTitle) {
		this.memoTitle = memoTitle;
	}

	public String getMemoContent() {
		return memoContent;
	}

	public void setMemoContent(String memoContent) {
		this.memoContent = memoContent;
	}

	public String getMemoRegDate() {
		return memoRegDate;
	}

	public void setMemoRegDate(String memoRegDate) {
		this.memoRegDate = memoRegDate;
	}

	public String getMemoModDate() {
		return memoModDate;
	}

	public void setMemoModDate(String memoModDate) {
		this.memoModDate = memoModDate;
	}
	
	
	

}


