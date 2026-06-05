package com.mahesh.sealedclass;
//They provide controlled inheritance 
//and improve maintainability and pattern matching.
public sealed interface Shape 
    permits circle,rectangle{}
