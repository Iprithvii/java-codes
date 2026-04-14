import javax.swing.*;

class Elligible{
public static void main(String[]args){
String Age=JOptionPane.showInputDialog("Enter age");
int no=Integer.parseInt(Age);
if (no>18)
{
System.out.println( "Elligible for marriage");
}
else {
System.out.println( " Not elligible for marriage");
}
}
}