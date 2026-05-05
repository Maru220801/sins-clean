#version 150
#moj_import <fog.glsl>

uniform vec4 ColorModulator;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;
uniform float GameTime;

uniform vec3 ShadowColor; // darkness tint (usually black/gray)
uniform vec3 RimColor; // glow at the sphere horizon
uniform float DarkIntensity; // scales overall darkness alpha
uniform float MaskStart; // smoothstep start over cos(theta)
uniform float MaskEnd; // smoothstep end over cos(theta)
uniform float Sharpness; // center shaping (power)
uniform float RimStart; // rim starts at edge = 1-cos(theta)
uniform float RimWidth; // rim band width
uniform float RimPower; // rim shaping (power)
uniform float RimStrength; // rim color multiplier
uniform float DitherAmount; // 0..0.2 is typical

in float vertexDistance;
in vec3 vViewPos;
in vec3 vNormalVS;
in vec4 vColor;

out vec4 fragColor;

float hash12(vec2 p){
return fract(sin(dot(p, vec2(127.1,311.7))) * 43758.5453);
}

void main(){
vec3 V = normalize(-vViewPos); // fragment -> camera
float cosT = clamp(dot(vNormalVS, V), 0.0, 1.0);
// 0 at edge, 1 at center
float m = smoothstep(MaskStart, MaskEnd, cosT);
m = pow(m, max(0.0001, Sharpness));

// dither to hide banding
float d = hash12(gl_FragCoord.xy + GameTime * 23.0) - 0.5;
m = clamp(m + d * DitherAmount, 0.0, 1.0);

// rim near horizon of the sphere
float edge = 1.0 - cosT;
float rim = smoothstep(RimStart, RimStart + RimWidth, edge);
rim = pow(rim, max(0.0001, RimPower)) * m;

vec3 tint  = vColor.rgb * ColorModulator.rgb;
vec3 color = (ShadowColor + RimColor * rim * RimStrength) * tint;

float alpha = clamp(m * DarkIntensity * vColor.a * ColorModulator.a, 0.0, 1.0);

vec4 outCol = vec4(color, alpha);
fragColor = linear_fog(outCol, vertexDistance, FogStart, FogEnd, FogColor);
}