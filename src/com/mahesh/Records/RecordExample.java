package com.mahesh.Records;
//Records are immutable data carriers 
//that reduce boilerplate code and improve readability.
/*Records automatically generate:
Constructor
Getters
equals()
hashCode()
toString()*/
public record RecordExample(long id,String name,String email) {}

