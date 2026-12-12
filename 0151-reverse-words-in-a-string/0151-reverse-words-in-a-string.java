class Solution {
    public String reverseWords(String s) {
StringBuilder result = new StringBuilder();
    char[] ch = s.toCharArray(); // now teh string is array of char

    int i = ch.length - 1;

    while(i >= 0){

        while(i >= 0 && ch[i]==' '){
            i--;
        }
        if(i<0) break;
    int end = i;// mark teh end of the word

    while(i >= 0 && ch[i] !=' '){
        i--;
    }
    int start = i + 1;

    if(result.length() > 0){
        result.append(' ');
    }

    for(int j = start; j <= end; j++){
        result.append(ch[j]);
    }
    }
    return result.toString();
}
}