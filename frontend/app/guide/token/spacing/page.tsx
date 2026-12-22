import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"
import "./spacing.css"

type SpacingItem = {
  width: number
  desc: string
}

const spacingList: SpacingItem[] = [
  { width: 4, desc: "기본 단위" },
  { width: 8, desc: "라벨–입력 · 필터 버튼 사이" },
  { width: 12, desc: "버튼 안 아이콘–글자" },
  { width: 16, desc: "입력창 좌우" },
  { width: 18, desc: "작은 버튼 · 선택칩 좌우" },
  { width: 26, desc: "버튼 좌우 · 카드 안쪽" },
  { width: 40, desc: "화면 좌우 여백 (데스크톱)" },
  { width: 56, desc: "섹션 제목–내용" },
  { width: 160, desc: "섹션 위아래 (데스크톱)" },
]

const page = () => {
  return (
    <div className="content">
      <Title
        title="Spacing"
        desc="4px을 기본 단위로 씁니다. 이름의 숫자가 px 값이라 space12는 12px입니다."
      />

      <GuideBox title="스케일">
        <ul className="typeList">
          {spacingList.map((spacing) => (
            <li className="typeItem" key={spacing.width}>
              <span className="typeTitle">space{spacing.width}</span>
              <div className="typeDesc">
                <div className="spacingBar" style={{ width: spacing.width }} />
              </div>
              <span className="typeInfo">{spacing.desc}</span>
            </li>
          ))}
        </ul>
      </GuideBox>
    </div>
  )
}

export default page
