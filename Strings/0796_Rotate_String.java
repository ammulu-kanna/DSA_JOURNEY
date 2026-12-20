class Solution {
    public boolean rotateString(String s, String goal) {
    // char arr[]=s.toCharArray();
    // int n=arr.length;
    // for (int i=0;i<n-1;i++){
    //     char temp=arr[i];
    //     arr[i]=arr[i+1];
    //     arr[i+1]=temp;
    // }
    // String result=new String(arr);
    // return result==goal;

    if(s.length()!=goal.length()){
        return false;
    }
    String doubled=s+s;
    for(int i=0;i<s.length();i++){
        //if(doubled.substring(i,i+s.length()).equals(goal)){
        if(doubled.substring(i,i+s.length()).contains(goal)){
            return true;
        }
    }
  return false;

    }
}