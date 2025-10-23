package com.example.myapplication.stack

import java.util.Stack


fun main() {
    println(validateParentheses("(})"))
}

fun validateParentheses(string: String): Boolean {
    val stack = Stack<Char>()
    for (char in string) {
        if (char == '(' || char == '{' || char == '[') {
            stack.push(char)
        } else if (stack.isNotEmpty()) {
            if (char == ')' && stack.peek() == '(') stack.pop()
            else if (char == '}' && stack.peek() == '{') stack.pop()
            else if (char == ']' && stack.peek() == '[') stack.pop()
            else return false
        }else if (char == ')' || char == '}' || char == ']') {
            return false
        }
    }
    return stack.isEmpty()
}


