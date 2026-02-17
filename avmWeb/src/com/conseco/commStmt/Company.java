package com.conseco.commStmt;

public class Company {
	private String company = "";
	private String companyName = "";
	private String address = "";
	private String city = "";
	private String state = "";
	private String zipCode = "";
	private String fileNetCompanyType = "10";
	private boolean printCompany = false;
	private String companyExtra = "";


	public String getAddress() {
		return address;
	}

	public String getCity() {
		return city;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
		this.setCompanyName();
	}

	public String getCompanyName() {
		return companyName;
	}

	public String getState() {
		return state;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setCompanyName() {
		if (this.company.equals("001")) {
			this.companyName = "Washington National Insurance Company";
			this.companyExtra = "FKA: Conseco Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
		} else if (this.company.equals("010")) {
			this.companyName = "Wilcac Life Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
		} else if (this.company.equals("01A")) {
			this.companyName = "Wilcac Life Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
		} else if (this.company.equals("020")) {
			this.companyName = "Senior Health Insurance Company of Pennsylvania";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
		} else if (this.company.equals("025")) {
			this.companyName = "Washington National Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
		} else if (this.company.equals("030")) {
			this.companyName = "Washington National Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
		} else if (this.company.equals("040")) {
			this.companyName = "Washington National Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.printCompany = true;
		} else if (this.company.equals("041")) {
			this.companyName = "Washington National Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.printCompany = true;
		} else if (this.company.equals("047")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Conseco Life Insurance Company of Texas";
			this.printCompany = true;
		} else if (this.company.equals("230")) {
			this.companyName = "Colonial Penn Life Insurance Company";
			this.address="399 Market Street";
			this.city = "Philadelphia";
			this.state = "PA";
			this.zipCode = "19106";
		} else if (this.company.equals("049")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Bankers Conseco Life Insurance Company";
		} else if (this.company.equals("070")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Jefferson National Life Insurance Company";
			this.printCompany = true;
		} else if (this.company.equals("085")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Primerica Life Insurance Company";
		} else if (this.company.equals("08P")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Primerica Life Insurance Company";
		} else if (this.company.equals("087")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "American Health and Life Insurance Company";
		} else if (this.company.equals("CAF")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Washington National Insurance Company";
			this.companyExtra = "FKA: Conseco Health Insurance Company";
		} else if (this.company.equals("935")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Universal Fidelity Life";
		} else if (this.company.equals("INV")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Jefferson National Life Insurance Company";
		} else if (this.company.equals("011")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Washington National Insurance Company";
			this.companyExtra = "FKA: Conseco Insurance Company";
		} else if (this.company.equals("113")) {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Jefferson National Life Insurance Company";
		} else if (this.company.equals("404")) {
			this.companyName = "Washington National Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
		} else if (this.company.equals("410")) {
			this.companyName = "Wilcac Life Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
		} else if (this.company.equals("423")) {
			this.companyName = "Wilcac Life Insurance Company";
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
		} else {
			this.address="P.O. Box 1956";
			this.city = "Carmel";
			this.state = "IN";
			this.zipCode = "46082-1956";
			this.companyName = "Unknown Company: " + this.company;
		}
	}

	public String getFileNetCompanyType() {
		return fileNetCompanyType;
	}

	public void setFileNetCompanyType(String fileNetCompanyType) {
		this.fileNetCompanyType = fileNetCompanyType;
	}

	public boolean isPrintCompany() {
		return this.printCompany;
	}

	public String getCompanyExtra() {
		return companyExtra;
	}
}
