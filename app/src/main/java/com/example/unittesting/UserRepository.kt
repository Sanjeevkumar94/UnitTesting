package com.example.unittesting

 open class UserRepository {
    val users = listOf<User>(
        User(1, "sanj", "sanj@yopmail.com", "12"),
        User(1, "sanj2", "sanj2@yopmail.com", "123")
    )


   open  fun loginUser(email: String,password: String): LOGIN_STATUS{
        val users= users.filter { user -> user.email==email }

       return if(users.size==1){
            if(users[0].password==password){
                LOGIN_STATUS.SUCCESS
            } else{
                LOGIN_STATUS.INVALID_PASSWORD
            }

        } else{
            LOGIN_STATUS.INVALID_USER
        }
    }
}