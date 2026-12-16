
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set=new HashSet<>(wordList);
        if(!set.contains(endWord)){
            return 0;
        }
        Queue<String>q=new LinkedList<>();
        q.add(beginWord);
        set.remove(beginWord);
        int count=1;
        while(!q.isEmpty()){
            int size=q.size();
         for(int j=0;j<size;j++){
             String s=q.remove();
             if(s.equals(endWord)){
                return count;
                }
           char arr[]=s.toCharArray();
           for(int i=0;i<arr.length;i++){
               char original=arr[i];
               for(char c='a';c<='z';c++){
                     arr[i]=c;
                     String b=new String(arr);
                     if(set.contains(b)){
                            q.add(b);
                            set.remove(b);
                        }
                    }

                    arr[i]=original;
                }
            }

            count++;
        }

        return 0;
    }
}
