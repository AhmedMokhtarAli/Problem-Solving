package com.example.myapplication.stack

import java.util.Stack

/**
 * Problem link:
 * https://leetcode.com/problems/min-stack/description/
 *
 * ## MinStack
 * A stack data structure that supports:
 * - push(x): Push element x onto stack
 * - pop(): Removes the element on top of the stack
 * - top(): Get the top element
 * - getMin(): Retrieve the minimum element in the stack
 *
 * All operations are O(1) time.
 *
 * Implementation details:
 * - Uses two stacks:
 *   1. `stack`     → stores all elements
 *   2. `minStack`  → stores the current minimum element at each level
 *
 * Example:
 * ```
 * Input:
 * ["MinStack","push","push","push","getMin","pop","top","getMin"]
 * [[],[-2],[0],[-3],[],[],[],[]]
 *
 * Output:
 * [null,null,null,null,-3,null,0,-2]
 * ```
 */
class MinStack {

    /** Main stack to store values */
    private val stack = Stack<Int>()

    /** Auxiliary stack to track minimums */
    private val minStack = Stack<Int>()

    /**
     * Pushes a new value onto the stack.
     * Also updates the minStack if the new value is smaller
     * than or equal to the current minimum.
     *
     * @param `val` the value to be pushed
     */
    fun push(`val`: Int) {
        stack.push(`val`)
        // Push into minStack if empty or new val <= current min
        if (minStack.isEmpty() || `val` <= minStack.peek()) {
            minStack.push(`val`)
        }
    }

    /**
     * Removes the top element from the stack.
     * If the popped value equals the current minimum, also pop from minStack.
     */
    fun pop() {
        if (stack.isEmpty()) return
        val top = stack.pop()
        if (top == minStack.peek()) {
            minStack.pop()
        }
    }

    /**
     * Returns the top element of the stack without removing it.
     *
     * @return the top element
     * @throws NoSuchElementException if the stack is empty
     */
    fun top(): Int {
        if (stack.isEmpty()) {
            throw NoSuchElementException("Stack is empty — no top element available!")
        }
        return stack.peek()
    }

    /**
     * Returns the current minimum element in the stack.
     *
     * @return the minimum value
     * @throws NoSuchElementException if the stack is empty
     */
    fun getMin(): Int {
        if (minStack.isEmpty()) {
            throw NoSuchElementException("Stack is empty — no minimum available!")
        }
        return minStack.peek()
    }
}

/**
 * Example test case — can be run directly in Android Studio
 * or Kotlin Playground to verify the implementation.
 */
fun main() {
    val obj = MinStack()

    obj.push(-2)
    obj.push(0)
    obj.push(-3)

    println("getMin() → ${obj.getMin()}") // Expected: -3
    obj.pop()
    println("top() → ${obj.top()}")       // Expected: 0
    println("getMin() → ${obj.getMin()}") // Expected: -2
}
