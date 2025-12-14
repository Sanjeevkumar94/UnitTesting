package com.example.unittesting.utility

class Utils {

    fun validPassword(input: String) = when{
        input.isBlank()-> "Psssword is required field"
        input.length<6 -> "length should be greater than 6"
        input.length>15-> "length should be less than 15"
        else ->"valid"
    }



    fun reverseString(input: String?):String{

        if(input==null){
            throw IllegalArgumentException("input required")
        }
        var reverseString=""

       for ( i in input!!.length-1 downTo 0){
           var char = input!![i]
           reverseString += char
       }
        return reverseString
    }

}