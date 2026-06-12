## Overview
This project is a Simple Text Editor developed using Object-Oriented Programming (OOP) concepts in Java. It uses `StringBuilder` to efficiently store and manipulate text.

The application allows users to:
- Add text
- Display text
- Reverse text
- Delete a portion of text
- Clear all text

## Features

- Add new text to the document
- View current text
- Reverse the entire text
- Delete text using start and end indexes
- Clear all text from the document
- Menu-driven console interface

## Technologies Used

- Java
- OOP Concepts
  - Class
  - Object
  - Constructor
  - Encapsulation
  - Methods
- StringBuilder
- Scanner

## Project Structure

```
Main.java
 ├── Document Class
 │    ├── addText()
 │    ├── displayText()
 │    ├── reverseText()
 │    ├── deleteText()
 │    └── clearText()
 │
 └── Main Class
      └── Menu-driven execution
```

## How to Run

### Compile

```bash
javac Main.java
```

### Execute

```bash
java Main
```

## Sample Output

```text
1. Add Text
2. Display Text
3. Reverse Text
4. Delete Text
5. Clear Text
6. Exit

Enter Choice: 1
Enter Text: Hello World

Enter Choice: 2
Text: Hello World

Enter Choice: 3
Text after reverse: dlroW olleH

Enter Choice: 5
Text Cleared

Enter Choice: 6
Exiting...
```

## OOP Concepts Implemented

### Encapsulation
The text data is stored in a private variable:

```java
private StringBuilder text;
```

### Constructor
Initializes the text editor with an empty document.

```java
Document() {
    text = new StringBuilder();
}
```

### Methods
All text operations are performed through methods such as:

- addText()
- displayText()
- reverseText()
- deleteText()
- clearText()

## Future Enhancements

- Undo / Redo functionality
- Find and Replace feature
- Word Counter
- Character Counter
- File Handling (Save/Load)
- GUI using Java Swing or JavaFX

 
**OUTPUT**
<img width="1892" height="1112" alt="image" src="https://github.com/user-attachments/assets/97d629dd-ce4d-434e-9356-02c1fda5933f" />

## Author
**Shalu Singh** 
