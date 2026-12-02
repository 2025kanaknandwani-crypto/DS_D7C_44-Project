import java.util.Scanner;

class Stack {
String[] pages = new String[100]; int top = -1;

void push(String page) {
if (top == pages.length - 1) {
System.out.println("Stack Overflow!"); return;
}
pages[++top] = page;
}

String pop() {
if (top == -1)
return null;

return pages[top--];
}

String peek() {
if (top == -1)
return null;

return pages[top];
}

boolean isEmpty() {
return top == -1;
}

void display() {
if (isEmpty()) {
System.out.println("Browser history is empty."); return;
}

for (int i = top; i >= 0; i--)
System.out.println(pages[i]);
}

void clear() { top = -1;
}
}

public class BrowserHistoryManager {
public static void main(String[] args) { Scanner sc = new Scanner(System.in); Stack back = new Stack();
Stack forward = new Stack();

String current = null; int choice;

do {
System.out.println("\n===== BROWSER NAVIGATION =====\n"); System.out.println("1. Visit a webpage");
System.out.println("2. Back");
System.out.println("3. Forward");
System.out.println("4. Show current page");
System.out.println("5. Show browser history"); System.out.println("6. Delete current page"); System.out.println("0. Exit");

System.out.print("\nEnter choice: "); choice = sc.nextInt();
sc.nextLine();

switch (choice) {
 
case 1:
System.out.print("Enter webpage: "); String page = sc.nextLine();

if (current != null)
back.push(current);

current = page; forward.clear();

System.out.println("Visited: " + current); break;

case 2:
if (back.isEmpty()) {
System.out.println("Cannot go back!");
} else {
forward.push(current); current = back.pop();
System.out.println("Current page: " + current);
}
break;

case 3:
if (forward.isEmpty()) {
System.out.println("Cannot go forward!");
} else {
back.push(current);
current = forward.pop();
System.out.println("Current page: " + current);
}
break;

case 4:
if (current == null)
System.out.println("No webpage is currently open."); else
System.out.println("Current page: " + current); break;

case 5:
if (current == null && back.isEmpty()) {
System.out.println("Browser history is empty.");
} else {
System.out.println("\nCurrent page: " + current);

System.out.println("\nBack Stack:"); back.display();

System.out.println("\nForward Stack:"); forward.display();
}
break;

case 6:
if (current == null) {
System.out.println("No current page to delete.");
} else {
System.out.println("Deleted: " + current); current = back.pop();
forward.clear();

if (current == null)
System.out.println("No webpage is currently open."); else
System.out.println("Current page: " + current);
}
break; case 0:
System.out.println("Exiting Browser Navigation..."); break;

default:
System.out.println("Invalid choice!");
}

} while (choice != 0);

sc.close();
}
}
