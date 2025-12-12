# **b) De quelles variables d’instance de Shape hérite la classe Circle ?**

La classe Circle hérite des attributs public de Shape.

Dans la classe Shape :

```java
double x, y ;
```

Ces deux attributs ont une visibilité par défaut, ils sont accessibles dans la sous-classe Circle car dans le même fichier.

Donc Circle hérite de  x et y.


# **c) Ajouter setRadius et getRadius**

La variable radius est private, donc accessible uniquement depuis Circle.

On ajoute :

```java
public void setRadius(double r) {
    radius = r;
}

public double getRadius() {
    return radius;
}
```

# **d) Ajouter la variable surface et modifier le reste**

### 1. Ajouter l’attribut surface

```java
private double surface;
```

### 2. Mettre à jour setRadius pour recalculer la surface

```java
public void setRadius(double r) {
    radius = r;
    surface = PI * radius * radius;
}
```

###  3. Ajouter un getter pour surface

```java
public double getSurface() {
    return surface;
}
```

###  4. Modifier toString()

```java
public String toString() {
    return super.toString() + 
           " Rayon : " + radius + 
           " Surface : " + surface;
}
```
