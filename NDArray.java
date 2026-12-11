public class NDArray<T> {
    private Object[] data;
    private final int[] dimensions;

    public NDArray(int[] dimensions) {
        if (dimensions == null || dimensions.length == 0)
            throw new IllegalArgumentException("Dimensions array can't be empty or null.");

        int dimension = 1;
        for (int d : dimensions) {
            if (d <= 0)
                throw new IllegalArgumentException("Dimensions should be greater that 0.");
            
            dimension *= d;
        }
        
        this.dimensions = dimensions.clone();
        this.data = new Object[dimension];
    }

    public void assign(int[] position, T value) {
        if (position == null || position.length == 0)
            throw new IllegalArgumentException("Position array can't be null.");
        if (position.length != dimensions.length)
            throw new IllegalArgumentException("Not enough arguments in position array.");
        
        int offset = calculateOffset(position);
        
        this.data[offset] = value;
    }
    
    @SuppressWarnings("unchecked")
    public T read(int[] position) {
        if (position == null || position.length == 0)
            throw new IllegalArgumentException("Position array can't be null.");
        if (position.length != dimensions.length)
            throw new IllegalArgumentException("Not enough arguments in position array.");

        int offset = calculateOffset(position);
        
        Object num = this.data[offset];
        return (T) num;
    }


    private int calculateOffset(int[] position) {
        int offset = 0;
        int dimension = 1;

        for (int i = dimensions.length - 1; i >= 0; i--) {
            if (position[i] < 0 || position[i] >= dimensions[i])
                throw new IllegalArgumentException("Coordinate at dimension " + i + " is out of bounds: " + position[i]);

            offset += position[i] * dimension;
            dimension *= dimensions[i];
        }

        return offset;
    }

    // Returning clone to prevent data manipulation
    public Object[] getData() {
        return data.clone();
    }
    
    // Returning clone to prevent dimension manipulation
    public int[] getDimensions() {
        return dimensions.clone();
    }

    public void setData(Object[] data) {
        throw new UnsupportedOperationException("Whole data can't be changed at one. Use assign() instead.");
    }

    public void setDimensions(int[] dimensions) {
        throw new UnsupportedOperationException("Dimensions can't be changed.");
    }
}
