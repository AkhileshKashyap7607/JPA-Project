package com.akhilesh.basic.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Address {
		@Id
		private Integer houseNo;
		@Column(length=25)
		private String houseName;
		private Double pinCode;
		public Integer getHouseNo() {
			return houseNo;
		}
		public void setHouseNo(Integer houseNo) {
			this.houseNo = houseNo;
		}
		public String getHouseName() {
			return houseName;
		}
		public void setHouseName(String houseName) {
			this.houseName = houseName;
		}
		public Double getPinCode() {
			return pinCode;
		}
		public void setPinCode(Double pinCode) {
			this.pinCode = pinCode;
		}
}
