DXC Technical Assessment -  Encoder

**How to Run Application
There's 2 options to run this Encoder Application:
Option 1: Intellij IDEA

1. Open the project in IntelliJ IDEA.
2. Ensure Java 17 SDK is configured.
3. Navigate to: src/main/java/com/amirah/encoder/Main.java
4. Click the Run button beside the main() method.
5. Follow the console prompts to enter:
           a. Offset character
           b. Plain text to encode

Option 2: Option 2: Maven (Run Tests)

1. Compile the project: mvn clean compile
2. Run unit tests: mvn test
---

**Project Structure

Under src/main/java/com/amirah/encoder is where I place

-----
**Project Description

This project implements an encoder/decoder using a dynamic shift table.
The first character of the encoded string represents the offset used for encoding.
The remaining characters are shifted forward according to the offset value.
During decoding, the offset character is read and used to restore the original plaintext.

Assumptions:
Space is treated as a valid character since it appears in the sample input provided in the assignment
Any character not in the reference table will throw an `IllegalArgumentException`

---
** Code explanation

Suppose the reference table is: ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789()*+-:/
And the chosen offset character is: B

The position of B in the table is:
A = 0
B = 1
C = 2
and so on

Therefore , offset = 1
For the plaintext word HELLO
The first character is H is at position 7
To encode it, we move backward by the offset amount which is 7 - 1 = 6
Position 6 is G
Therefore, H → becomes G when we encode with offset character B

The same process is applied to every character :)

The formula I use in my code is this :
int shiftedIndex = (currentIndex - offset + REFERENCE_TABLE.length())% REFERENCE_TABLE.length();
currentIndex - offset → shifts character backward
+ REFERENCE_TABLE.length → prevents negative index
% REFERENCE_TABLE.length  → ensures circular wrapping within the table


---

**Technologies

- Java 17
- Object-Oriented Programming
- Maven

----

**Design

The solution demonstrates OOP by:

- Using an Encoder interface
- Implementing the interface with ShiftEncoder class
- Separating business logic from application entry point (Main class)
- Asking User input for plain text that needs to encode
- Handling invalid inputs through exception validation.