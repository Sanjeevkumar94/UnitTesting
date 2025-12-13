package com.example.unittesting.utility

class Helper {

    fun isPalindrome(input: String): Boolean{

        var right=0
        var left=input.length-1
        var isPalindrone=true

        while (right<left){

            if (input[right]!=input[left]){
                isPalindrone=false
                break
            }
            right++
            left--
        }
        return isPalindrone
    }
}