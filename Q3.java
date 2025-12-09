/*String Problem #1
Find First Non-Repeating Character
Write a program that takes a string input and returns the first character that does not repeat.
If all characters repeat, return "None".
Example:
Input: "swiss" → Output: "w"
Input: "aabbcc" → Output: "None"*/


class Test{
    public static void main(String args[]) {
        String s = "swiss";
        char result = 0; 

        for (int i = 0; i < s.length(); i++) {
            //char ch = s.charAt(i);
            for(int j=i+1; j<s.length(); j++){
                if(s.charAt(i) == s.charAt(j)){
                    result = s.charAt(i);
                    return;
                }
                
            }
        }
        if(result == 0){
            System.out.println("none");
        }
        else {
            System.out.println(result);
        }
    }
}