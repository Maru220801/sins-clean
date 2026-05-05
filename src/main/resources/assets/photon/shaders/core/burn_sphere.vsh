#version 150
in vec3 Position;   // Позиция вершины (локальное пространство)
in vec4 Color;      // Цвет вершины (RGB = позиция, A = время жизни 0→1)
out vec4 vColor;    // Передаем цвет + время жизни в фрагментный шейдер
out float vLife;    // Время жизни (0 = начало, 1 = конец)
uniform mat4 ModelViewMat;  // Матрица модели-видения
uniform mat4 ProjMat;       // Матрица проекции

void main() {
    vColor = Color;
    vLife = Color.a; // Время жизни берётся из альфа-канала
    gl_Position = ProjMat * (ModelViewMat * vec4(Position, 1.0));
}