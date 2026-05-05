#version 150
#moj_import <fog.glsl>
uniform vec4 ColorModulator;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;
uniform float GameTime;
uniform vec3 Axis;
uniform vec3 ModelCenter;
uniform float Scale;
uniform float FlowDir;
uniform float StripeFreq;
uniform float Width;
uniform float EdgeSoft;
uniform float WarpAmp;
uniform float WarpScale;
uniform float WarpSpeed;
uniform float FlowSpeed;
uniform float FlickerAmp;
uniform float FlickerSpeed;
uniform vec3 StreakColor;
uniform float HDR;
uniform float alphaMultiplier;
uniform float VertexTint;
uniform float DebugSolid;
in float vertexDistance;
in vec4 vColor;
in vec3 vModelPos;
out vec4 fragColor;
void basisFromAxis(vec3 a, out vec3 b, out vec3 c){
a = normalize(a);
vec3 tmp = (abs(a.y) < 0.999) ? vec3(0.0,1.0,0.0) : vec3(1.0,0.0,0.0);
b = normalize(cross(a, tmp));
c = cross(a, b);
}
void main(){
if (DebugSolid > 0.5){
vec3 color = StreakColor * HDR;
float alpha = clamp(vColor.a * alphaMultiplier, 0.0, 1.0);
fragColor = linear_fog(vec4(color, alpha), vertexDistance, FogStart, FogEnd, FogColor);
return;
}
float t = GameTime;
vec3 p = (vModelPos - ModelCenter) * Scale;
vec3 a = normalize(Axis);
vec3 bx, cx; basisFromAxis(a, bx, cx);
float s = dot(p, a);
vec2 q = vec2(dot(p, bx), dot(p, cx));
float warp = 0.5 * ( sin(q.x * WarpScale + t * WarpSpeed)
+ sin(q.y * WarpScale * 1.31 - t * WarpSpeed * 1.17) ) * WarpAmp;
float phase = s * StripeFreq + FlowDir * t * FlowSpeed + warp;
float d = abs(fract(phase) - 0.5);
float w0 = max(Width, 0.0001);
float mask = 1.0 - smoothstep(w0, w0 + max(EdgeSoft, 0.0001), d);
mask *= (1.0 + FlickerAmp * sin(t * FlickerSpeed + s * 2.0));
vec3 tintRGB = mix(vec3(1.0), vColor.rgb * ColorModulator.rgb, clamp(VertexTint, 0.0, 1.0));
float baseA = vColor.a * ColorModulator.a;
float emission = mask * HDR;
vec3 color = StreakColor * tintRGB * emission;
float alpha = clamp(baseA * emission * max(alphaMultiplier, 0.0), 0.0, 1.0);
fragColor = linear_fog(vec4(color, alpha), vertexDistance, FogStart, FogEnd, FogColor);
}