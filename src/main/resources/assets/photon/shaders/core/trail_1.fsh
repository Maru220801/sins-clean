#version 150

#moj_import <fog.glsl>
#moj_import <photon:particle_utils.glsl>
#moj_import <photon:noise.glsl>
#define PI 3.14159265

uniform sampler2D Texture;
uniform sampler2D SamplerGradient;

uniform sampler2D Mask1;
uniform sampler2D Mask2;

uniform vec4 ColorModulator;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;
uniform float GameTime;

uniform vec4 HDR_Color1;
uniform vec4 HDR_Color2;
uniform vec4 HDR_Color3;
uniform vec2 NoiseScale;
uniform float TimeFactor;

//in float vertexDistance;
in vec2 texCoord0;
in vec4 vertexColor;
//in vec3 vertexNormal;

out vec4 fragColor;

vec4 lerp(vec4 a, vec4 b, float t){
    return a * (1-t) + b * t;
}

void main() {
    float g = getGradientValue(SamplerGradient, 0, texCoord0.x).a;
    float g2 = getGradientValue(SamplerGradient, 1, texCoord0.y).a;
    float g3 = getGradientValue(SamplerGradient, 2, texCoord0.x).a;
    float g4 = getGradientValue(SamplerGradient, 3, texCoord0.y).a;
    //float color = texture(Texture, texCoord0);
    //vec4 color = vec4(vec3(1), g);
    float m1 = texture(Mask1, texCoord0).z;
    float noise = perlinNoise(texCoord0 * NoiseScale + vec2(0, -GameTime * 12000 * TimeFactor));

    noise = 0.5 * (-cos(PI * noise) + 1);

    float mix_factor = perlinNoise(texCoord0 * NoiseScale + vec2(0, -GameTime * 12000 * TimeFactor - 114514));
    mix_factor = 0.5 * (-cos(PI * mix_factor) + 1);

    vec4 hdr = lerp(lerp(HDR_Color1, HDR_Color3, mix_factor), HDR_Color2, g3);
    hdr = lerp(hdr, lerp(HDR_Color2, HDR_Color3, mix_factor), g4);
    fragColor = vec4(hdr.xyz, hdr.a * noise * m1 * g * g2);

    //fragColor = color;
}