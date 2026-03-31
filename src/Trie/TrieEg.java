package Trie;

public class TrieEg {
    TrieNode root;

    public TrieEg()
    {
        root = new TrieNode();
    }

    public void insert(String key)
    {
        TrieNode cur = root;
        for(char ch : key.toCharArray())
        {
            if(cur.children[ch - 'a'] == null)
                cur.children[ch - 'a'] = new TrieNode();
            cur = cur.children[ch - 'a'];
        }
        cur.isLeaf = true;
    }

    public boolean search(String key)
    {
        TrieNode cur = root;
        for(char ch : key.toCharArray())
        {
            if(cur.children[ch - 'a'] == null)
                return false;
            cur = cur.children[ch - 'a'];
        }
       return cur.isLeaf;
    }

    public boolean isPrefix(String key)
    {
        TrieNode cur = root;
        for(char ch : key.toCharArray())
        {
            if(cur.children[ch - 'a'] == null)
                return false;
            cur = cur.children[ch - 'a'];
        }
        return true;
    }

    public static void main(String[] args) {
        TrieEg trie = new TrieEg();

        String keys[] = {"area", "are", "over", "hide", "hid"};

        String searchKeys[] = {"are","hid","trade"};

        String prefixKeys[] = {"ov","hi","group"};

        for(String str : keys)
            trie.insert(str);

        for(String str : searchKeys)
        {
            System.out.print(trie.search(str)+" ");
        }
        System.out.println();
        for(String str : prefixKeys)
        {
            System.out.print(trie.isPrefix(str)+" ");
        }
    }
}
