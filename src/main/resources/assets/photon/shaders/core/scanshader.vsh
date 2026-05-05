#version 330 core

#moj_import <fog.glsl>

uniform sampler2D Sampler2; // lightmap
uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform int FogShape;

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV1;

out float vertexDistance;
out vec3 vViewPos;
out vec3 vNormalVS;
out vec4 vColor;

void main() {
vec4 view = ModelViewMat * vec4(Position, 1.0);
vViewPos = view.xyz;
// Approx inward normal for a sphere centered at model origin
vec3 n_obj = normalize(Position);
vec3 n_vs  = normalize(mat3(ModelViewMat) * n_obj);
vNormalVS = -n_vs; // looking from inside the sphere

vertexDistance = fog_distance(view.xyz, FogShape);

vec4 lm = texelFetch(Sampler2, UV1 / 16, 0);
vColor = vec4(Color.rgb * lm.rgb, Color.a);

gl_Position = ProjMat * view;
}