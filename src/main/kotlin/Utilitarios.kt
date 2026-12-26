package org.example

object Utilitarios{


    fun resumirDados(nome:String?,apelido:String?,email:String?,senha:String?):String{
        println("Quantidade de caracteres no apelido:${apelido?.length ?: "Apelido não declarado!"}")
        println("Email com as letras em maiúsculo:${email?.uppercase() ?: "Email não declarado!"}")
        println()
        return "Informações => Nome:${nome ?: "Nome não declarado."}|Apelido:${apelido ?: "Apelido não declarado."}|Email:${email ?: "Email não declarado."}|Senha:${senha ?: "Senha não declarada."}"
    }
}