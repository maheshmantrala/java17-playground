package com.mahesh.Records;

public class MaincLASS {

	public static void main(String[] args) {
		RecordExample r=new RecordExample(1l,"mahesh","mantrala@123.COM");
		  System.out.println(r);
		  System.out.println(r.email());
		  System.out.println(r.id());

	}

}
