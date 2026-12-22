import Title from "@/shared/components/Title/Title"
import "./radius.css"
import GuideBox from "@/shared/components/guideBox/GuideBox"

type RadiusItem = {
  radius: string;
  title: string;
  info: string;
  desc: string;
}

const radiusList: RadiusItem[] = [
  { radius: "roundedXs", title: "radiusXs", info: "3px · .roundedXs", desc: "카드 안 스켈레톤 바" },
  { radius: "roundedSm", title: "radiusSm", info: "6px · .roundedSm", desc: "기술 태그" },
  { radius: "roundedMd", title: "radiusMd", info: "10px · .roundedMd", desc: "버튼 · 입력창 · 선택칩" },
  { radius: "roundedLg", title: "radiusLg", info: "14px · .roundedLg", desc: "작업 카드 · 지도" },
  { radius: "roundedXl", title: "radiusXl", info: "16px · .roundedXl", desc: "패널 · 사이드 카드" },
  { radius: "roundedFull", title: "radiusFull", info: "999px · .roundedFull", desc: "점 · 원형 노드" },
]

const page = () => {
  return (
    <div className="content">
      <Title
        title="Radius"
        desc="작은 태그부터 큰 패널까지, 요소가 커질수록 모서리도 더 둥글어집니다."
      />

      <GuideBox title="스케일">
        <ul className="typeList">
          {radiusList.map((radius) => (
            <li className="typeItem" key={radius.title}>
              <div className={`radiusBox ${radius.radius}`}></div>
              <span className="typeTitle">{radius.title}</span>
              <span className="typeDesc">{radius.desc}</span>
              <span className="typeInfo">{radius.info}</span>
            </li>
          ))}
        </ul>
      </GuideBox>
    </div>
  )
}

export default page
