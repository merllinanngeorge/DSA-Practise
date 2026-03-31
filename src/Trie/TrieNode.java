package Trie;

class TrieNode {
    TrieNode[] children;
    boolean isLeaf;

    public TrieNode()
    {
        children = new TrieNode[26];
        isLeaf = false;
    }
}
