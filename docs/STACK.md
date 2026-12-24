| [Home](../README.md) | [Linked List](LINKED_LIST.md) | [Sorting](SORTING.md) | **[ Stack ]** | [Queue](QUEUE.md) | [Tree](TREE.md) | [Graph](GRAPH.md) | [Technical Report](TECHNICAL_REPORT.md) |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |

# Stack & Expression Conversion Module

Package: `algodat.stack`

---

## Overview

Upgrades the original unpackaged `StackQueue/Stack.java` and `StackQueue/MainStack.java` into a typed `Stack` ADT interface, a `LinkedStack` composing `algodat.linkedlist.SinglyLinkedList`, and a hardened `InfixToPostfix` converter/evaluator supporting both spaced and unspaced expressions, right-associative exponentiation (`^`), and validation guards.

| Class / Interface | Kind | Backing Structure | Purpose |
| :--- | :--- | :--- | :--- |
| `Stack` | Interface | — | LIFO Abstract Data Type contract |
| `LinkedStack` | Implementation | `SinglyLinkedList` | O(1) push/pop/peek by operating on the list head |
| `InfixToPostfix` | Utility | `LinkedStack` | Shunting-yard infix-to-postfix conversion and evaluation |

---

## API Reference

### `Stack` & `LinkedStack`

| Signature | Description |
| :--- | :--- |
| `void push(Object data)` | Pushes an element onto the top of the stack |
| `Object pop()` | Removes and returns the top element, or `null` if empty |
| `Object peek()` | Returns the top element without removing it, or `null` if empty |
| `boolean isEmpty()` | Returns `true` if stack has no elements |
| `int size()` | Returns current number of stacked elements |
| `void clear()` | Removes all elements |
| `void printStack()` | Prints stack contents from top to bottom |

### `InfixToPostfix`

| Signature | Description |
| :--- | :--- |
| `boolean isOperator(String token)` | Checks membership in `{+, -, *, /, ^}` |
| `int precedence(String operator)` | Returns `1` (`+`, `-`), `2` (`*`, `/`), or `3` (`^`) |
| `List<String> tokenize(String expression)` | Splits spaced or compact arithmetic expressions into tokens |
| `String toPostfix(String infix)` | Converts infix to space-delimited postfix; rejects mismatched parentheses |
| `int evaluatePostfix(String postfix)` | Evaluates numeric postfix expression; guards division by zero |
| `int evaluateInfix(String infix)` | Convenience wrapper calling `evaluatePostfix(toPostfix(infix))` |

---

## Time & Space Complexity

| Operation | Time Complexity | Space Complexity |
| :--- | :---: | :---: |
| `LinkedStack.push` / `pop` / `peek` | O(1) | O(1) per op / O(n) total |
| `LinkedStack.isEmpty` / `size` / `clear` | O(1) | O(1) |
| `InfixToPostfix.tokenize` | O(n) | O(n) |
| `InfixToPostfix.toPostfix` | O(n) | O(n) |
| `InfixToPostfix.evaluatePostfix` | O(n) | O(n) |

---

## Usage Example

```java
import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;
import algodat.stack.Stack;

Stack stack = new LinkedStack();
stack.push("A");
stack.push("B");
Object top = stack.pop(); // "B"

String postfix = InfixToPostfix.toPostfix("( 3 + 4 ) * 2"); // "3 4 + 2 *"
int value = InfixToPostfix.evaluatePostfix(postfix);        // 14
int power = InfixToPostfix.evaluateInfix("2 ^ 3 ^ 2");      // 512 (right-associative)
```

## Run Demo

```powershell
java -cp out algodat.demo.StackDemo
```

---

| [← Sorting](SORTING.md) | [Home](../README.md) | [Queue →](QUEUE.md) |
| :--- | :---: | ---: |
