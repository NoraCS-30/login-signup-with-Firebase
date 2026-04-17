package com.example.login_signup

import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class AuthViewModel: ViewModel() {
    //انشاء كائن
    private val auth:FirebaseAuth=FirebaseAuth.getInstance()

    private val _authState= MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authState


    //كل مره يتم استدعاء ينفذ هذه الدالة
    init {
        checkAuthStatus()
    }
    fun checkAuthStatus(){
        //اذا كان لا يوجد مستخدم حالي
        if(auth.currentUser==null){
            _authState.value=AuthState.UnAuthenticated
        }
        else{
            _authState.value=AuthState.Authenticated
        }
    }
     //تسجيل دخول
    fun SignIn(email:String,password:String){
        if(email.isEmpty() || password.isEmpty()){
            _authState.value=AuthState.Error("Email or Password is Empty")
            return
        }
        auth.signInWithEmailAndPassword(email,password)
            //اذا اكتمل المهمة
            .addOnCompleteListener { task ->
                if(task.isSuccessful){
                    _authState.value=AuthState.Authenticated
                }
                else{
                    _authState.value=AuthState.Error(task.exception?.message ?:"FALSE")
                }
            }
    }


    fun SignUp(email:String,password:String,confirmPass:String){
        if(email.isEmpty() || password.isEmpty() || confirmPass.isEmpty()){
            _authState.value = AuthState.Error("Email or Password is Empty")

            return
        }
        if(password==confirmPass) {
            auth.createUserWithEmailAndPassword(email, password)
                //اذا اكتمل المهمة
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        _authState.value = AuthState.Authenticated
                    } else {
                        _authState.value = AuthState.Error(task.exception?.message ?: "FALSE")
                    }
                }
        }
        else{
            _authState.value = AuthState.Error("password not match with confirm password")
        }
    }

    fun signOut(){
        auth.signOut()
        _authState.value=AuthState.UnAuthenticated
    }
}

sealed class AuthState{
    object Authenticated:AuthState()
    object UnAuthenticated:AuthState()
    data class Error(val message:String):AuthState()
}


