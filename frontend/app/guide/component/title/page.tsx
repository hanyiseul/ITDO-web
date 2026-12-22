import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"

const basicCode = `<Title title="제목" desc="제목 아래에 들어가는 설명입니다." />`

const page = () => {
  return (
    <div className="content">
      <Title
        title="Title"
        desc="가이드 페이지의 제목과 설명입니다. 시안의 섹션 제목은 SectionHead로 따로 만듭니다."
      />

      <GuideBox
        title="기본"
        code={basicCode}
        collapsible
      >
        <Title title="제목" desc="제목 아래에 들어가는 설명입니다." />
      </GuideBox>
    </div>
  )
}
export default page
