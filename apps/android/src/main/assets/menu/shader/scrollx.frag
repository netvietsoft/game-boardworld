precision highp float; // Define float precision
precision highp int;   // Define int precision

uniform sampler2D u_texture;
varying vec4 v_color;
varying vec2 v_texCoords;//between uv,uv2
uniform vec2 uv;
uniform vec2 uv2;
uniform vec2 resolution;
uniform vec2 texSize;//size of texture
uniform float time;

uniform int i_scaleTex;//1->scale,0->no scale
uniform vec2 v2_scrollSpeed;
uniform vec2 v2_percent;//0f-1f

vec2 UV(){//0f->1f
    return (v_texCoords-uv)/(uv2-uv);
}
vec2 applyRegionOffset(vec2 position, vec4 regionUV) {
    vec2 size = vec2(regionUV.z - regionUV.x, regionUV.w - regionUV.y);
    position = position * size + regionUV.xy;
    return position;
}
vec2 GetImgUV(vec2 mainUV){
    if (i_scaleTex==1) return mainUV;
    vec2 pos = resolution*mainUV;
    return mod(floor(pos),floor(texSize))/texSize;
}
void main() {
    vec4 uvRegion = vec4(uv.x,uv.y,uv2.x,uv2.y);
    vec2 mainUV = UV();
    vec4 color = texture2D(u_texture, applyRegionOffset(fract((GetImgUV(mainUV) - 0.5)/(vec2(1.0, 1.0)) + 0.5 + v2_scrollSpeed*time), uvRegion));
    if (mainUV.x>v2_percent.x || 1.0-mainUV.y>v2_percent.y) color.a = 0.0;//1.0-mainUV.y->(bot->top)
    color.a = color.a*v_color.a;
    gl_FragColor = color;
}