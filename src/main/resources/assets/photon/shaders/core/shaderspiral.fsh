#version 150
#moj_import <fog.glsl>

uniform vec4 ColorModulator;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;
uniform float GameTime;

uniform float StripeFreq;     
uniform float ScrollSpeed;   
uniform float Curvature;     
uniform float BaseAngle;      
uniform float Warp1;          
uniform float Warp2;          
uniform float NoiseScale;    
uniform float Thickness;      
uniform float Breakup;        
uniform float EdgeRadius;   
uniform float EdgeFeather;   
uniform vec3 HighlightColor;  
uniform vec3 ShadowColor;     
uniform float HDR;        
uniform float alphaMultiplier;

in float vertexDistance;
in vec2 uv;
in vec2 local;
in vec4 vertexColor;

out vec4 fragColor;

mat2 rot2(float a){ float c=cos(a), s=sin(a); return mat2(c,-s,s,c); }
float tri(float x){ return abs(fract(x)-0.5)*2.0; }

vec2 h22(vec2 p){
    p = vec2(dot(p, vec2(127.1,311.7)), dot(p, vec2(269.5,183.3)));
    return -1.0 + 2.0*fract(sin(p)*43758.5453123);
}
float gnoise(vec2 p){
    vec2 i = floor(p), f = fract(p);
    vec2 u = f*f*(3.0-2.0*f);
    float a = dot(h22(i+vec2(0,0)), f-vec2(0,0));
    float b = dot(h22(i+vec2(1,0)), f-vec2(1,0));
    float c = dot(h22(i+vec2(0,1)), f-vec2(0,1));
    float d = dot(h22(i+vec2(1,1)), f-vec2(1,1));
    return mix(mix(a,b,u.x), mix(c,d,u.x), u.y);
}
float fbm2(vec2 p){
    float v=0.0, a=0.5;
    mat2 m = mat2(0.8,-0.6,0.6,0.8);
    for(int i=0;i<5;i++){
        v += a * gnoise(p);
        p = m * p * 2.0 + 13.37;
        a *= 0.5;
    }
    return v;
}

void main(){
    float t = GameTime;

    vec2 p = rot2(BaseAngle) * local;

    vec2 w1 = vec2(fbm2(p*NoiseScale + vec2(0.0, 1.7) + t*0.25),
                   fbm2(p*NoiseScale + vec2(3.1,-2.4) - t*0.29));
    vec2 w2 = vec2(fbm2(p*NoiseScale*1.9 - t*0.11),
                   fbm2(p*NoiseScale*1.3 + t*0.17));
    p += Warp1*w1 + Warp2*w2;

    float sCoord = p.x + Curvature * p.y * abs(p.y);

    float wave = 1.0 - tri(sCoord * StripeFreq - t*ScrollSpeed);

    float bands = smoothstep(Thickness, 1.0, wave);

    float n = 0.5 + 0.5*fbm2(p*NoiseScale*2.3 + vec2(4.2,-2.0) + t*0.4);
    float breaks = smoothstep(0.3, 0.9, n + (1.0-Thickness)*0.2);
    float maskStripes = bands * mix(1.0, breaks, Breakup);

    float circle = 1.0 - smoothstep(EdgeRadius, EdgeRadius + EdgeFeather, length(local));
    float mask = maskStripes * circle;

    vec3 tint = ColorModulator.rgb * vertexColor.rgb;
    vec3 color = mix(ShadowColor * tint, HighlightColor * tint, mask) * max(HDR, 0.0);
    float alpha = vertexColor.a * mask * max(alphaMultiplier, 0.0);

    vec4 outCol = vec4(color, alpha);
    fragColor = linear_fog(outCol, vertexDistance, FogStart, FogEnd, FogColor);
}