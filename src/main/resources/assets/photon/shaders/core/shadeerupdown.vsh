#version 330 core
uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform float GameTime;
uniform float Progress;
uniform float UseAuto;
uniform float AutoSpeed;
uniform float BoundsRadius;
uniform float ExpandMax;
uniform float RippleAmp;

in vec3 Position;

out vec3 vPosLocal;
out float vProg;

void main(){
float t = GameTime;
float p = (UseAuto > 0.5) ? clamp(t * AutoSpeed, 0.0, 1.0) : clamp(Progress, 0.0, 1.0);
vec3 n = normalize(Position);
float phase = dot(n, vec3(12.3, 7.1, 3.7));
float ripple = sin(phase + t * 6.0) * RippleAmp * (1.0 - p);
float expand = ExpandMax * p + ripple;
vec3 displaced = Position + n * expand * BoundsRadius;
vPosLocal = displaced;
vProg = p;
gl_Position = ProjMat * (ModelViewMat * vec4(displaced, 1.0));
}