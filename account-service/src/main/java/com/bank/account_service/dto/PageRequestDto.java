package com.bank.account_service.dto;

public class PageRequestDto {	
	
	 private int page;
	 private int size;
	 private String sortBy;
	 private String direction;
	 
	 public int getPage() {
		 return page;
	 }
	 public void setPage(int page) {
		 this.page = page;
	 }
	 public int getSize() {
		 return size;
	 }
	 public void setSize(int size) {
		 this.size = size;
	 }
	 public String getSortBy() {
		 return sortBy;
	 }
	 public void setSortBy(String sortBy) {
		 this.sortBy = sortBy;
	 }
	 public String getDirection() {
		 return direction;
	 }
	 public void setDirection(String direction) {
		 this.direction = direction;
	 }
	 
	 
}
