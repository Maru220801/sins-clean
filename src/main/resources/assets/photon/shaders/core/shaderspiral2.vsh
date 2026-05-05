#version 330 core

#moj_import <fog.glsl>
#moj_import <photon:particle.glsl>

uniform sampler2D Sampler2; // lightmap
uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform int FogShape;

out float vertexDistance;
out vec2 uv;
out vec2 local;
out vec4 vertexColor;

void main(){
    ParticleData d = getParticleData();
    vec4 view = ModelViewMat * vec4(d.Position, 1.0);

    vertexDistance = fog_distance(view.xyz, FogShape);
    uv = d.UV;
    local = d.UV - vec2(0.5); // центр билборда

    // светокарта только по RGB, альфа — исходная
    vec4 lm = texelFetch(Sampler2, d.LightUV / 16, 0);
    vertexColor = vec4(d.Color.rgb * lm.rgb, d.Color.a);

    gl_Position = ProjMat * view;
}