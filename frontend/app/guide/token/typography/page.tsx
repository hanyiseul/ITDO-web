import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"
import "./typography.css"

type FontItem = {
  font: string;
  title: string;
  desc: string;
}

type TypeItem = {
  title: string;
  titleDesc: string;
  desc: string;
  info: string;
  font: string;
  fontName: string;
}

const fontList: FontItem[] = [
  { font: "fontDisplay", title: "Space Grotesk", desc: "영문 제목 · 버튼" },
  { font: "fontBody", title: "Pretendard", desc: "국문 · 본문" },
  { font: "fontMono", title: "JetBrains Mono", desc: "라벨 · 코드" },
]

const typeList: TypeItem[] = [
  { title: "textH2", titleDesc: "섹션 제목", desc: "Selected work", info: "56–104px", font: "fontDisplay", fontName: "Space Grotesk" },
  { title: "textH3", titleDesc: "패널 제목", desc: "Infra & DevOps", info: "48px", font: "fontDisplay", fontName: "Space Grotesk" },
  { title: "textH4", titleDesc: "목차 행", desc: "Web Service", info: "40px", font: "fontDisplay", fontName: "Space Grotesk" },
  { title: "textTitleLg", titleDesc: "폼 단계", desc: "기본 정보", info: "26px", font: "fontDisplay", fontName: "Space Grotesk" },
  { title: "textTitle", titleDesc: "탭 · FAQ", desc: "견적은 어떻게 받나요?", info: "22px", font: "fontDisplay", fontName: "Space Grotesk" },
  { title: "size16", titleDesc: "본문", desc: "구축한 팀이 그대로 운영을 이어갑니다.", info: "16px", font: "fontBody", fontName: "Pretendard" },
  { title: "textCaption", titleDesc: "보조 문구", desc: "웹사이트 구축", info: "14px", font: "fontBody", fontName: "Pretendard" },
  { title: "textMonoSize", titleDesc: "섹션 라벨", desc: "// 01 — works", info: "13px", font: "fontMono", fontName: "JetBrains Mono" },
  { title: "textLabel", titleDesc: "입력 라벨", desc: "MAIL", info: "12px", font: "fontMono", fontName: "JetBrains Mono" },
]

const page = () => {
  return (
    <div className="content">
      <Title
        title="Typography"
        desc="제목은 Space Grotesk, 본문은 Pretendard, 라벨은 JetBrains Mono를 씁니다."
      />

      <GuideBox title="서체">
        {fontList.map((font) => (
          <div className="typographyBox" key={font.font}>
            <div className={`typographyTitle ${font.font}`}>가나다 Aa</div>
            <div className="typographyDesc">{font.title}</div>
            <span className="typographyInfo">--{font.font} · {font.desc}</span>
          </div>
        ))}
      </GuideBox>

      <GuideBox
        title="타입 스케일"
        desc="767px 이하 화면에서는 제목 크기가 작아집니다. Space Grotesk에는 한글이 없어서 한글은 Pretendard로 보입니다."
      >
        <ul className="typeList">
          {typeList.map((type) => (
            <li className="typeItem" key={type.title}>
              <div className="typeTitle">
                <p className="titleComponent">{type.title}</p>
                <span className="titleDesc">{type.titleDesc}</span>
              </div>
              <div className={`typeDesc ${type.font}`} style={{ fontSize: `var(--${type.title})` }}>{type.desc}</div>
              <div className="typeInfo typeFont">
                <p className="typeFontName">{type.fontName}</p>
                <p>--{type.font}</p>
                <p>{type.info}</p>
              </div>
            </li>
          ))}
        </ul>
      </GuideBox>
    </div>
  )
}

export default page
