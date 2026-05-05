#version 150
in vec3 Position;
in vec3 Normal;
in vec2 UV0;
uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
out vec2 vUV;
out vec4 vProj;
void main() {
vUV = UV0;
vec4 viewPos = ModelViewMat * vec4(Position, 1.0);
vProj = ProjMat * viewPos;
gl_Position = vProj;
}