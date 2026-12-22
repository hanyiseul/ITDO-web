import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"
import "./color.css"

const page = () => {
  const backgrounds = [
    {
      className: "bgBackground",
      name: "colorBg",
      hex: "#050505",
      desc: "페이지 바탕",
    },
    {
      className: "bgMuted",
      name: "colorBgRaised",
      hex: "#0B0B0B",
      desc: "섹션 바탕 · 패널",
    },
    {
      className: "bgInput",
      name: "colorSurfaceInput",
      hex: "#0E0E0E",
      desc: "입력창 · 아코디언",
    },
    {
      className: "bgCard",
      name: "colorSurface",
      hex: "#111111",
      desc: "카드 · 플로팅 카드",
    },
    {
      className: "bgSecondary",
      name: "colorSurfaceInset",
      hex: "#1E1E1E",
      desc: "카드 안 블록",
    },
    {
      className: "bgGray200",
      name: "colorDivider",
      hex: "#232323",
      desc: "구분선",
    },
    {
      className: "bgGray300",
      name: "colorBorder",
      hex: "#2A2A2A",
      desc: "카드 · 패널 테두리",
    },
    {
      className: "bgGray400",
      name: "colorBorderControl",
      hex: "#333333",
      desc: "칩 · 태그 테두리",
    },
  ];

  const texts = [
    {
      bg: "bgForeground",
      className: "textForeground",
      name: "colorText",
      hex: "#F5F5F3",
      desc: "기본 텍스트",
    },
    {
      bg: "bgGray800",
      className: "textSecondary",
      name: "colorTextBody",
      hex: "#D6D6D2",
      desc: "본문",
    },
    {
      bg: "bgGray700",
      className: "textMuted",
      name: "colorTextMuted",
      hex: "#A3A3A0",
      desc: "보조 텍스트 · 라벨",
    },
    {
      bg: "bgGray500",
      className: "textGray500",
      name: "colorTextDim",
      hex: "#6E6E6E",
      desc: "흐린 텍스트 · 장식용",
    },
  ];

  const brands = [
    {
      bg: "bgPrimary",
      className: "bgPrimary",
      name: "colorAccent",
      hex: "#FF6A13",
      desc: "포인트 컬러",
    },
    {
      bg: "bgPrimaryHover",
      className: "bgPrimaryHover",
      name: "colorAccentHover",
      hex: "#FF7A2E",
      desc: "포인트 컬러 hover",
    },
    {
      bg: "bgPrimaryLight",
      className: "bgPrimaryLight",
      name: "colorAccentSoft",
      hex: "rgba(255, 106, 19, 0.10)",
      desc: "추천 카드 배경",
    },
    {
      bg: "bgBlack",
      className: "textPrimaryForeground",
      name: "colorOnAccent",
      hex: "#050505",
      desc: "포인트 컬러 위 글자",
    },
    {
      bg: "bgSuccess",
      className: "bgSuccess",
      name: "colorSuccess",
      hex: "#9BE15D",
      desc: "성공",
    },
    {
      bg: "bgDestructive",
      className: "bgDestructive",
      name: "colorDanger",
      hex: "#F04452",
      desc: "에러 · 삭제",
    },
    {
      bg: "bgWarning",
      className: "bgWarning",
      name: "colorWarning",
      hex: "#FFB454",
      desc: "경고",
    },
    {
      bg: "bgInfo",
      className: "bgInfo",
      name: "colorInfo",
      hex: "#8AB4F8",
      desc: "안내",
    },
  ];

  return (
    <div className="content">
      <Title
        title="Color"
        desc="모든 색은 variables.css의 CSS 변수입니다."
      />

      <GuideBox
        title="Background"
        desc="면과 경계"
      >
        {backgrounds.map((bg) => (
          <div className="colorBox" key={bg.name}>
            <div className={`color ${bg.className}`}></div>

            <div className="colorDesc">
              <strong>--{bg.name}</strong>
              <span>.{bg.className}</span>
              <span>{bg.hex}</span>
              <span>{bg.desc}</span>
            </div>
          </div>
        ))}
      </GuideBox>

      <GuideBox
        title="Text"
        desc="글자색"
      >
        {texts.map((tc) => (
          <div className="colorBox" key={tc.name}>
            <div className={`color ${tc.bg}`}></div>

            <div className="colorDesc">
              <strong>--{tc.name}</strong>
              <span>.{tc.className}</span>
              <span>{tc.hex}</span>
              <span>{tc.desc}</span>
            </div>
          </div>
        ))}
      </GuideBox>

      <GuideBox
        title="Brand · Status"
        desc="액션과 상태"
      >
        {brands.map((brand) => (
          <div className="colorBox" key={brand.name}>
            <div className={`color ${brand.bg}`}></div>

            <div className="colorDesc">
              <strong>--{brand.name}</strong>
              <span>.{brand.className}</span>
              <span>{brand.hex}</span>
              <span>{brand.desc}</span>
            </div>
          </div>
        ))}
      </GuideBox>
    </div>
  )
}
export default page
