void main() {
int[] sira = {61, 3, 8, 99, 10, 18, 27, 12, 55, 1};
int gecici;
int i = 0;

while (i < sira.length - 1) {

        for (int j = 0; j < sira.length - 1 - i; j++) {
        if (sira[j] > sira[j + 1]) {
gecici = sira[j];
sira[j] = sira[j + 1];
sira[j + 1] = gecici;}}
i++;}

        System.out.println("Sıralı dizi: ");
for (int k = 0; k < sira.length; k++) {
    System.out.println(sira[k] + " ");
}}