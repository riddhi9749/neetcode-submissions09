class MyHashSet {
  private boolean[] present; 
    // Index = key, Value = whether key exists in the set

    public MyHashSet() {
        present = new boolean[1_000_001];
        //key ranges fromm 0 to 1000000
    }
    
    public void add(int key) {
        present[key] = true; //mark key as present
    }
    
    public void remove(int key) {
        present[key] =  false; //mark key as absent
        
    }
    
    public boolean contains(int key) {
        return present[key]; //return key exists or not
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */